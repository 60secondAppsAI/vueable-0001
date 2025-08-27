<template> 


    <div>
        <div class="row card-container">
            <div class="col option-card" v-for="option in options" :key="option.optionId">
                <div class="option-info">
                
                         <div class="option-image">
                            <img :src="require('@/assets/a01.png')" alt="Option image" class="option-img" />
                        </div>

        		<div class="option-name"><a :href="'#option/' +  option.optionId"  target="_blank" class="option-link">{{ option.description }}</a></div>
		  	        		<div class="option-detail">{{ option.votes }}</div>
	  
                </div>
            </div>
        </div>
    </div>
</template>
  
<script>

export default {
    components: {
    },
    props: {
        options: Array,
    },

    methods: {

    },
};
</script>
  
<style scoped>
.card-container {
    display: flex;
    column-gap: 15px;
    flex-wrap: wrap;
    margin: 5px;

}

.card {
    max-width: 230px;

}

.option-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.option-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.option-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.option-info {
    margin-top: 0px;
}

.option-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.option-details p {
    margin-top: 0px;
    text-align: left;
}

.option-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.option-image {
	height: 200px;

}

.option-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
