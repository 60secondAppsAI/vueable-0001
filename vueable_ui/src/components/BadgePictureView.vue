<template> 


    <div>
        <div class="row card-container">
            <div class="col badge-card" v-for="badge in badges" :key="badge.badgeId">
                <div class="badge-info">
                
                         <div class="badge-image">
                            <img :src="require('@/assets/a01.png')" alt="Badge image" class="badge-img" />
                        </div>

        		<div class="badge-name"><a :href="'#badge/' +  badge.badgeId"  target="_blank" class="badge-link">{{ badge.name }}</a></div>
		  	        		<div class="badge-detail">{{ badge.description }}</div>
	        		<div class="badge-detail">{{ badge.awardedDate }}</div>
	  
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
        badges: Array,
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

.badge-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.badge-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.badge-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.badge-info {
    margin-top: 0px;
}

.badge-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.badge-details p {
    margin-top: 0px;
    text-align: left;
}

.badge-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.badge-image {
	height: 200px;

}

.badge-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
