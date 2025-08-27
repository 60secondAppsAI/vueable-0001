<template> 


    <div>
        <div class="row card-container">
            <div class="col picture-card" v-for="picture in pictures" :key="picture.pictureId">
                <div class="picture-info">
                
                         <div class="picture-image">
                            <img :src="require('@/assets/a01.png')" alt="Picture image" class="picture-img" />
                        </div>

        		<div class="picture-name"><a :href="'#picture/' +  picture.pictureId"  target="_blank" class="picture-link">{{ picture.url }}</a></div>
		  	        		<div class="picture-detail">{{ picture.description }}</div>
	  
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
        pictures: Array,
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

.picture-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.picture-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.picture-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.picture-info {
    margin-top: 0px;
}

.picture-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.picture-details p {
    margin-top: 0px;
    text-align: left;
}

.picture-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.picture-image {
	height: 200px;

}

.picture-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
